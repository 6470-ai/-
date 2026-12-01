#!/usr/bin/env bash
# ============================================================
# 部署后验证脚本（Linux / macOS）
# 用法：bash scripts/deploy-verify.sh http://服务器IP:8080/charging-pile
# 返回 0 表示全部通过；任一失败返回 1
# ============================================================
set -u

BASE="${1:-http://localhost:8080/charging-pile}"
FAIL=0

check_get() {
  local name="$1" url="$2"
  local body code
  body=$(curl -sS -m 15 -w "\n%{http_code}" "$url" 2>/dev/null)
  code=$(printf '%s' "$body" | tail -n1)
  trg=$(printf '%s' "$body" | head -n -1 | head -c 200)
  if [ "$code" = "200" ] && printf '%s' "$trg" | grep -q '"code":200'; then
    echo "[PASS] $name  ($url)"
  else
    echo "[FAIL] $name  ($url)  http=$code  body=${trg}"
    FAIL=1
  fi
}

echo "== 目标: $BASE =="
check_get "桩位列表" "$BASE/pile/list"
check_get "统计总览" "$BASE/stats/overview"
check_get "计费明细" "$BASE/billing/list"

# 登录探测
code=$(curl -sS -m 15 -o /dev/null -w "%{http_code}" \
  -X POST "$BASE/user/login" \
  -H "Content-Type: application/json" \
  -d '{"username":"zhangsan","password":"123456"}' 2>/dev/null)
if [ "$code" = "200" ]; then
  echo "[PASS] 登录接口"
else
  echo "[FAIL] 登录接口 http=$code"
  FAIL=1
fi

if [ "$FAIL" -eq 0 ]; then
  echo "== 部署验证通过 =="
else
  echo "== 存在失败项，请查看 Tomcat 日志 =="
fi
exit "$FAIL"
