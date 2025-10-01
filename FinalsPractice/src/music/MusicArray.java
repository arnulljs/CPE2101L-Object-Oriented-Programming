package music;

public class MusicArray {
	public void printArray(Music[] array) {
	
		for(Music song : array) {
			System.out.println("============");
			System.out.printf("Song Title: %s\nSong Price: $%.2f\n", song.getTitle(), song.getPrice());
			System.out.println("============\n");
		}
	}	
}