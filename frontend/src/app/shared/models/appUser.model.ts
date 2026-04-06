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


export interface GraphUserDto {
  city?: string;
  department?: string;
  displayName?: string;
  employeeId?: string;
  givenName?: string;
  id?: string;
  jobTitle?: string;
  mail?: string;
  mailNickname?: string;
  officeLocation?: string;
  onPremisesSecurityIdentifier?: string;
  state?: string;
  surname?: string;
  preferredPhone?: string;
}

export class GraphUser implements GraphUserDto {
  constructor(
    public city?: string,
    public department?: string,
    public displayName?: string,
    public employeeId?: string,
    public givenName?: string,
    public id?: string,
    public jobTitle?: string,
    public mail?: string,
    public mailNickname?: string,
    public officeLocation?: string,
    public onPremisesSecurityIdentifier?: string,
    public state?: string,
    public surname?: string
  ) {}

  static from(o: Partial<GraphUserDto>): GraphUser {
    return new GraphUser(
      o.city, o.department, o.displayName, o.employeeId, o.givenName,
      o.id, o.jobTitle, o.mail, o.mailNickname, o.officeLocation,
      o.onPremisesSecurityIdentifier, o.state, o.surname
    );
  }
}
