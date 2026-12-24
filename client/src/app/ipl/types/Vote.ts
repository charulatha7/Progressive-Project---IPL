export class Vote {
  constructor(
    public voteId: number,
    public email: string,
    public category: string,
    public cricketerId: number,
    public teamId: number
  ) {}

  displayInfo(): void {
    console.log("Match ID: "+this.voteId);
    console.log("Email: "+ this.email);
  }
}