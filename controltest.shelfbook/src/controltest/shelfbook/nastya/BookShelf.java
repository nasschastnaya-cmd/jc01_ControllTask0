package controltest.shelfbook.nastya;

public class BookShelf {

	public static void main(String[] args) {
		
		int[] books = {2,3,1,4,6,1,1};
		int shelfWidth = 6;
		
		int shelfCount = calculateShelves(books,shelfWidth);
		
		
	}
	
	public static int calculateShelves(int[] books, int shelfWidth){
		
		if(books.length == 0) return 0;
		
		int shelvesCount = 1;
		int currentSum = 0;
		StringBuilder currentShelfBooks = new StringBuilder();
		
		for ( int i = 0; i < books.length; i++) {
			if( currentSum + books[i] <= shelfWidth) {
				if (currentSum > 0) currentShelfBooks.append(",");
				currentShelfBooks.append(books[i]);
				currentSum += books[i];
			} else {
				System.out.println("Полка" + shelvesCount + ": [" + currentShelfBooks + "] - " + currentSum + "см");
				shelvesCount++;
				currentSum = books[i];
				currentShelfBooks = new StringBuilder().append(books[i]);
			}
		}
		System.out.println("Полка" + shelvesCount + ": [" + currentShelfBooks + "] - " + currentSum + "см");
		System.out.println("Итого полок:" + shelvesCount);
		return shelvesCount;
	}
		
		

	

}
