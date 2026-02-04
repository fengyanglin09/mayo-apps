

export function formatBytes(bytes: number): string {
  if (!bytes) return '0 B';
  const k = 1024;
  const units = ['B', 'KB', 'MB', 'GB'];
  const i = Math.floor(Math.log(bytes) / Math.log(k));
  return `${(bytes / Math.pow(k, i)).toFixed(1)} ${units[i]}`;
}


export function isAcceptedFileType(file: File, accept: string): boolean {
  let tokens = accept.split(',').map(s => s.trim()).filter(Boolean);

  return tokens.some(t => {
    if (t === '*/*') return true; // accept all

    //i.e., image/*
    if (t.endsWith('/*')){
      let prefix = t.slice(0, t.indexOf('/'));
      return file.type.startsWith(prefix + '/');
    }

    // exact mime or extension match
    //i.e., application/pdf  or application/xml
    if (t.includes('/')) return file.type === t;

    //i.e., .pdf or .docx or .xlsx or .xml
    if (t.startsWith('.')) return file.name.toLowerCase().endsWith(t.toLowerCase());

    return false;
  });
}
