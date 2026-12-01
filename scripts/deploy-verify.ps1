# ============================================================
# Post-deploy verification (Windows PowerShell)
# Usage: powershell -ExecutionPolicy Bypass -File .\scripts\deploy-verify.ps1 -BaseUrl http://localhost:8080/charging-pile
# Exit code 0 = all checks passed
# ============================================================
param(
    [string]$BaseUrl = "http://localhost:8080/charging-pile"
)

$ErrorActionPreference = "Stop"
$fail = 0

function Check-Get {
    param([string]$Name, [string]$Url)
    try {
        $resp = Invoke-WebRequest -Uri $Url -UseBasicParsing -TimeoutSec 15
        $body = $resp.Content
        if ($resp.StatusCode -eq 200 -and $body -match '"code"\s*:\s*200') {
            Write-Output ("[PASS] {0}  ({1})" -f $Name, $Url)
        } else {
            Write-Output ("[FAIL] {0}  ({1})  http={2} body={3}" -f $Name, $Url, $resp.StatusCode, $body.Substring(0, [Math]::Min(120, $body.Length)))
            $script:fail = 1
        }
    } catch {
        Write-Output ("[FAIL] {0}  ({1})  error={2}" -f $Name, $Url, $_.Exception.Message)
        $script:fail = 1
    }
}

Write-Output ("== target: {0} ==" -f $BaseUrl)
Check-Get "pile list"   "$BaseUrl/pile/list"
Check-Get "stats"       "$BaseUrl/stats/overview"
Check-Get "billing"     "$BaseUrl/billing/list"

try {
    $login = Invoke-RestMethod -Uri "$BaseUrl/user/login" -Method Post -ContentType "application/json" `
        -Body '{"username":"zhangsan","password":"123456"}' -TimeoutSec 15
    if ($login.code -eq 200) {
        Write-Output "[PASS] login api"
    } else {
        Write-Output ("[FAIL] login api code={0}" -f $login.code)
        $script:fail = 1
    }
} catch {
    Write-Output ("[FAIL] login api error={0}" -f $_.Exception.Message)
    $script:fail = 1
}

if ($script:fail -eq 0) {
    Write-Output "== verification passed =="
} else {
    Write-Output "== verification failed, check Tomcat logs =="
}
exit $script:fail
