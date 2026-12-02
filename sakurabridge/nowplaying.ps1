# Fixed, local-only Windows system-media reader. No network, dynamic script or user commands.
$ErrorActionPreference = 'Stop'
[Console]::OutputEncoding = [System.Text.UTF8Encoding]::new($false)
$OutputEncoding = [System.Text.UTF8Encoding]::new($false)
Add-Type -AssemblyName System.Runtime.WindowsRuntime
$asTaskGeneric = ([System.WindowsRuntimeSystemExtensions].GetMethods() | Where-Object {
 $_.Name -eq 'AsTask' -and $_.GetParameters().Count -eq 1 -and $_.GetParameters()[0].ParameterType.Name -eq 'IAsyncOperation`1'
})[0]
function AwaitOp($op,$resultType) {
 if ($null -eq $op -or $null -eq $asTaskGeneric) { return $null }
 try { $task=$asTaskGeneric.MakeGenericMethod($resultType).Invoke($null,@($op)); if (-not $task.Wait(5000)) { return $null }; return $task.Result } catch { return $null }
}
function Bounded($value) { $text=[string]$value; if ($text.Length -gt 512) { return $text.Substring(0,512) }; return $text }
$mgrType=[Windows.Media.Control.GlobalSystemMediaTransportControlsSessionManager,Windows.Media.Control,ContentType=WindowsRuntime]
$propsType=[Windows.Media.Control.GlobalSystemMediaTransportControlsSessionMediaProperties,Windows.Media.Control,ContentType=WindowsRuntime]
$manager=AwaitOp $mgrType::RequestAsync() $mgrType
if ($null -eq $manager) { exit 1 }
while ($true) {
 $data=@{title='';artist='';app='';status='Closed';pos=0;end=0}
 try {
  $session=$manager.GetCurrentSession()
  if ($null -ne $session) {
   $app=[string]$session.SourceAppUserModelId
   if ($false -or $app -match '(?i)spotify|applemusic|apple\.music|itunes') {
    $props=AwaitOp $session.TryGetMediaPropertiesAsync() $propsType
    if ($null -ne $props) { $data.title=Bounded $props.Title; $data.artist=Bounded $props.Artist }
    $data.app=Bounded $app
    $data.status=[string]$session.GetPlaybackInfo().PlaybackStatus
    $timeline=$session.GetTimelineProperties()
    $data.pos=[long][Math]::Max(0,$timeline.Position.TotalSeconds)
    $data.end=[long][Math]::Max(0,$timeline.EndTime.TotalSeconds)
   }
  }
 } catch { }
 $data | ConvertTo-Json -Compress
 Start-Sleep -Milliseconds 1000
}
