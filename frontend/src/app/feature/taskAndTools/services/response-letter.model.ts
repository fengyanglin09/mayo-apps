export interface ResponseLetterRow {
  id: number | null;
  updtUser: string | null;
  updtTime: string | null; // ISO string, e.g. '2023-03-05T12:34:56.789Z'
  name: string | null;
  template: string | null;
  active: boolean | null;
  templateTxt: string | null;
}

