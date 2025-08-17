import java.util.ArrayList;
import java.util.List;

public class Album {
    private String name;
    private String artist;
    private List<Song> songs;

    public Album(String name, String artist) {
        this.name = name;
        this.artist=artist;
        this.songs=new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }

    public List<Song> getSongs() {
        return songs;
    }

    public void setSongs(List<Song> songs) {
        this.songs = songs;
    }
    //find song
    boolean findSong(String title){
        for(Song song : songs){
            if(song.getTitle().equals(title)){
                return true;
            }
        }
        return false;
    }
    // add song to the album
    String addSongToAlbum(String title, double duration){
        if(findSong(title)==false){
            Song s=new Song(title,duration);
            songs.add(s);
            return "Song is added in the album";
        }else{
            return " Song Already exist in the Album";
        }
    }
    //adding song into playlist from the album
     public String addSongToPlayListFromAlbum(String title, List<Song> Playlist){
        if(findSong(title)==true){
            for(Song s:this.songs){
                if(s.getTitle().equals(title)){
                    Playlist.add(s);
                    return "Song added to your playlist";
                }
            }
        }
        return "Song not present in the album";
    }
    public String addSongToPlayListFromAlbum(int trackno , List<Song> Playlist){
        int index=trackno-1;
        if(index>=0 && index<this.songs.size()){
            Playlist.add(this.songs.get(index));
            return "Song added to your playlist";
        }
        return "Invalid position of song ";
    }
}
