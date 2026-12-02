// Public Korean presets checked against the vendor's published voice library.
// Own stable IDs survive a later speech provider replacement. The operator maps
// them to a provider voice; they are independent of character/personality tone.
export const voicePresets=[
  {id:'ko-yeji',name:'예지',name_en:'Yeji',description:'또렷하고 부드러운 목소리',voice:'1a602be4-3b57-4bef-a270-dfa5efed0541'},
  {id:'ko-taehyun',name:'태현',name_en:'Taehyun',description:'편안한 남성 목소리',voice:'e1717dc3-b87b-4720-aa7f-b6db290e0609'},
  {id:'ko-yuna',name:'유나',name_en:'Yuna',description:'밝고 친근한 목소리',voice:'cac92886-4b7c-4bc1-a524-e0f79c0381be'}
];
export const defaultVoicePreset='ko-yeji';
export const publicVoicePresets=()=>voicePresets.map(({voice,...presentation})=>presentation);
export const voiceBindings=()=>Object.fromEntries(voicePresets.map(preset=>[preset.id,preset.voice]));
