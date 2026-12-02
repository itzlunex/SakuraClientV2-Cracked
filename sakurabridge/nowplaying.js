 ObjC.import('AppKit');
 function running(id){return $.NSRunningApplication.runningApplicationsWithBundleIdentifier(id).count > 0;}
 function clean(value){return String(value || '').slice(0,512);}
 var best=null, denied=false, failed=false;
 function read(id,label,spotify){
  if(!running(id)) return;
  try {
   var app=Application(id), state=String(app.playerState()).toLowerCase();
   if(state!=='playing' && state!=='paused') return;
   var track=app.currentTrack();
   var sample={title:clean(track.name()),artist:clean(track.artist()),app:label,status:state,
    pos:Number(app.playerPosition()) || 0,end:(Number(track.duration()) || 0)/(spotify?1000:1)};
   if(!best || state==='playing') best=sample;
  } catch(e){if(String(e).indexOf('-1743')>=0)denied=true;else failed=true;}
 }
 read('com.apple.Music','Apple Music',false);
 read('com.spotify.client','Spotify',true);
 JSON.stringify(best || {status:denied?'denied':failed?'error':'idle'});
