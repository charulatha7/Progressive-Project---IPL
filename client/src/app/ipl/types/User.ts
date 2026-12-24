export class User {
  constructor(
    public userId: number,
    public fullName: string,
    public username: string,
    public password: string,
    public email: string,
    public role: string
  ) {}

  displayInfo(): void {
    console.log("User ID: "+this.userId);
    console.log("Full Name: "+ this.fullName);
    console.log("Email: "+ this.email);
  }
}