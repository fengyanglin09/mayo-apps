export class AppUser {
  id?: string;
  applicationId?: any;
  lanId?: string;
  personId?: string;
  systemId?: string;
  fullName?: string;
  lastName?: string;
  firstName?: string;
  department?: string;
  jobTitle?: string;
  workSiteState?: string;
  workSiteCity?: string;
  mailLocation?: string;
  emailAddress?: string;
  accessDateTime?: Date;
  roles?: string[];
  photo?: Uint8Array|string;
}
