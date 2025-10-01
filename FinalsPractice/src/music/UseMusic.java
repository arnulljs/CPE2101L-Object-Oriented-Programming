package music;

public class UseMusic{
	public static void main(String[] args) {
		Pop popOne = new Pop("Juno");
		Pop popTwo = new Pop("Bed Chem");
		Pop popThree = new Pop("Espresso");
		Pop popFour = new Pop("Please Please Please");
		Pop popFive = new Pop("Taste");
		Rock rockOne = new Rock("Now I'm Here");
		Rock rockTwo = new Rock("Hammer To Fall");
		Rock rockThree = new Rock("I'm In Love With My Car");
		Rock rockFour = new Rock("Killer Queen");
		Rock rockFive = new Rock("Bohemian Rhapsody");
		
		Music[] songs = {popOne, popTwo, popThree, popFour, popFive, rockOne, rockTwo, rockThree, rockFour, rockFive};
		
		MusicArray newArray = new MusicArray();
		newArray.printArray(songs);
	}
}