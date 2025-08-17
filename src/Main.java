import jdk.dynalink.beans.StaticClass;

import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

       Album album1=new Album("Sanam teri kasam ","Arijit Singh");
       album1.addSongToAlbum("Sanam teri Kasam ",5.14);
       album1.addSongToAlbum("Bewajah ",5.08);
       album1.addSongToAlbum("Tera Chehra",4.34);

       Album album2=new Album("Best of Shreya Ghoshal","Shreya Ghoshal");
       album2.addSongToAlbum("Sunn Raha Hai" ,3.15);
       album2.addSongToAlbum("Mere Dholna",5.6);
       album2.addSongToAlbum("Manwa Laage",4.15);

       List<Song> myPlayList=new LinkedList<>();

        System.out.println(album2.addSongToPlayListFromAlbum("Sunn Raha Hai",myPlayList));
        System.out.println(album1.addSongToPlayListFromAlbum("Tera Chehra",myPlayList));
        System.out.println(album2.addSongToPlayListFromAlbum(2,myPlayList));
        System.out.println(album1.addSongToPlayListFromAlbum(2,myPlayList));
        System.out.println(album2.addSongToPlayListFromAlbum(3,myPlayList));

        play(myPlayList);
    }

    public static void play(List<Song> playList){
        ListIterator<Song> itr= playList.listIterator();
        if(playList.size()==0){
            System.out.println("Playlist is empty");
            return ;
        }
        boolean isnext;
        System.out.println("Current Playing Song");
        System.out.println(itr.next());
        isnext=true;

        Scanner sc=new Scanner(System.in);

        printMenu();
        while(true){
            System.out.println("Enter your Choice");
            int choice =sc.nextInt();

            switch(choice){
                case 1:
                    if(!isnext){
                        itr.next();
                    }
                    if(itr.hasNext()){
                        System.out.println("Current Playing Song");
                        System.out.println(itr.next());
                    }else{
                        System.out.println("You are at the end of Playlist");
                    }
                    break;
                case 2:
                    if(isnext){
                        itr.previous();
                    }
                    if(itr.hasPrevious()){
                        System.out.println("Current Playing Song");
                        System.out.println(itr.previous());
                    }else{
                        System.out.println("You are at the Start of Playlist");
                    }
                    break;
                case 3:
                    if(isnext==true){
                        if(itr.hasNext()) {
                            System.out.println(itr.next());
                            isnext = false;
                        }
                    }else{
                         if(itr.hasPrevious()) {
                             System.out.println(itr.previous());
                             isnext = true;
                         }
                    }
                    break;
                case 4:
                    itr.remove();
                    System.out.println("song deleted");
                    break;
                case 5:
                    printAllSong(playList);
                    break;
                case 6:
                    printMenu();
                    break;
                case 7:
                    break;
            }
        }
    }

   static void printAllSong(List<Song> playList){
        for(Song song: playList){
            System.out.println(song);
        }
        return;
    }
   static void printMenu(){
        System.out.println("1. Play next song");
        System.out.println("2. Play previous song");
        System.out.println("3. Play current song again");
        System.out.println("4. Delete current song");
        System.out.println("5. Show all songs");
        System.out.println("6. Show menu again");
        System.out.println("7. Exit");
    }
}