export class Match {
  constructor(
    public matchId: number,
    public firstTeamId: number,
    public secondTeamId: number,
    public matchDate: Date,
    public venue: string,
    public result: string,
    public status: string,
    public winnerTeamId: number
  ) {}

  displayInfo(): void {
    console.log("Match ID: "+this.matchId);
    console.log("Match Date: "+ this.matchDate);
    console.log("Match Venue: "+ this.venue);
  }
}