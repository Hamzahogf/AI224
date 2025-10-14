import java.io.File;

class exo2_5_lab2{
    public static void main(String[] args){
        String home = System.getProperty("user.home");
        String path = home + "/Desktop/Windos";
        File folder = new File(path);
        if(folder.exists()){
            System.out.println("exist");
        } else {
            if(folder.mkdirs()){
                System.out.println("created susseffuly");
            } else {
                System.out.println("fialed !");
            }
        }
        //Thread.sleep(5000); // wait 5seconds
        //Runtime.getRuntime().exec("sudo reboot");

    }
}