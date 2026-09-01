import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.text.DecimalFormat;
import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.io.RandomAccessFile;
import java.util.Collections;

//TODO:
// CheckDuplicates
// SetWarp
// DeleteWarp
// LoadWarp
// ArrayListroFile

//Set Up the flow:
// 1 Load/check for file upon mod initialization - check for dupes and rewrite them -> Save file as ArrayList - > Write ArrayList to file to reformate file
// STOP!!! Will ArrayList to File ensure the format is the same as what I need to CheckFile? enure this.
// 2 then, when someone runs SetWarp -> Check ArrayList for Dupes, give error or just append? Just append. -> Add to ArrayList -> ArrayListTo File
// Repeat same for Delete Warp -> Check ArrayList for Dupes, rewrite if needed, -> Delete from Array List -> Save ArrayList to File
//3 Loadwarp just getsindedx of ArrayList char, and returns index so you can get warp coordinates

// Once this flow is done, place this in mod package as separate file.

public class test {

    ArrayList<String[]> warp_dict = new ArrayList<String[]>();

    public static void main(String[] args) {

        // Find_or_CreateFile();
        // ReadFile();
        // WriteFile();
        
        // SavePos(filename, "Warp A", "1,2,3");

        //String filename = "filename.txt";
        test instance = new test(); //allows running of non-static methods. [classname] instance = new [ClassName]();
        //String result = instance.CheckFile(filename);
        //System.out.println(result);
        //instance.PrintArrayList();
        instance.GetArrayCoordinates(null);
        instance.findWarp("abc");
    }

    public static void Find_or_CreateFile() {

        System.out.println("Find_or_CreateFile");
        Path file = Path.of("filename.txt");
        try {
            // Create the empty file with default permissions, etc.
            Files.createFile(file);
            System.out.println("1");
        } catch (FileAlreadyExistsException x) {
            System.err.format("file named %s" + " already exists%n", file);
            System.out.println("1b");
        } catch (IOException x) {
            // Some other sort of failure, such as permissions.
            System.err.format("createFile error: %s%n", x);
            System.out.println("1c");
        }
    }

    public static void ReadFile() {
        System.out.println("ReadFile()");
        try (BufferedReader br = new BufferedReader(new FileReader("filename.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
                System.out.println("2");
            }
        } catch (IOException e) {
            System.out.println("Error reading file.");
        }
    }

    public static void FindOrCreateFile() {
        System.out.println("WriteFile()");
        try {
            File file = new File("filename2.txt");
            if (file.createNewFile()) {
                System.out.println("File created: " + file.getName());
            } else {
                System.out.println("File already exists.");
            }
        } catch (IOException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
    }

    public static void WriteFile() {
        System.out.println("WriteFile()");
        try {
            FileWriter myWriter = new FileWriter("filename.txt", true);
            myWriter.append("Files in Java might be tricky, but it is fun enough!");
            myWriter.append("\n");
            // myWriter.newLine();
            myWriter.close();
            System.out.println("Successfully wrote to the file.");
        } catch (IOException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
    }

    public static void DeleteLine(String filename, BufferedReader br) { // deletes line in file
    }

    public static void OverWriteLine() { // overwrites line in file with new line

    }

    public String CheckFile(String filename) { // checks that file is in proper [] array format

        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println("Checking line: " + line);
                String result = CheckLine(line, br);
                if (result.equals("Line is invalid")) {
                    System.out.println("Invalid line: " + line);
                    return result; // if it fails, return line.
                    // or, should I delete line and continue? i can do this by loading the entire
                    // file, and copying it to a a massive array, and omitting the bad data.
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file 1 " + e.getMessage());
        }

        return "File is valid";
    }

    public String CheckLine(String line, BufferedReader br) {// checks that line is in proper [] array format
        try {

            System.out.println("we reach here" + line);
            if (line.startsWith("[") && (line.endsWith("]") || line.endsWith("],") || line.endsWith("],'\n'"))) { // check
                                                                                                                  // if
                                                                                                                  // line
                                                                                                                  // starts
                                                                                                                  // with
                // [ and ends with ] or ],
                line = line.replace("[", "").replace("]", ""); // remove brackets

                String[] warp_info = line.split(","); // split by comma
                System.out.println(Arrays.toString(warp_info));

                for (int i = 0; i < warp_info.length; i++) { // check if array has less than 4 elements
                    if (i == 0) {
                        String warp_name = warp_info[i].toString().replace("\"", "");
                        System.out.println(warp_name);
                    } else {
                        try { // check if warp coords are actually numbers.
                            String warp_cord = warp_info[i].toString().replace("\"", "");
                            Double.parseDouble(warp_cord); // check if cord is a number
                            System.out.println(warp_cord);
                        } catch (NumberFormatException e) {
                            String error = "Invalid cord: " + warp_info[i];
                            System.out.println(error);
                            return error; // delete line at this point. if file is empty, it was an invalid file.
                        }
                    }

                }
                // if we reach here, most likely warp_info is good.
                LoadLineToArray(warp_info); // loads line into array, and returns array to be used in SavePos() or
                                            // whatever.

            } else {
                System.out.println("Invalid line: " + line);
                String error = "Invalid line: " + line;
                return error;
            }

        } catch (Exception e) {
            System.out.println("Error reading file.");
            String error = "Error reading file.";
            return error;
        }

        return "Line is valid";
    }

    public static String CheckFile_old(String filename) { // checks that file is in proper [] array format

        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                while ((line = br.readLine()) != null) {
                    if (line.startsWith("[") && (line.endsWith("]") || line.endsWith("],"))) { // check if line starts
                                                                                               // with
                                                                                               // [ and ends with ] or
                                                                                               // ],
                        line = line.replace("[", "").replace("]", ""); // remove brackets

                        String[] warp_info = line.split(","); // split by comma
                        System.out.println(Arrays.toString(warp_info));

                        for (int i = 0; i < warp_info.length; i++) { // check if array has less than 4 elements
                            if (i == 0) {
                                String warp_name = warp_info[i].toString().replace("\"", "");
                                System.out.println(warp_name);
                            } else {
                                try { // check if warp coords are actually numbers.
                                    String warp_cord = warp_info[i].toString().replace("\"", "");
                                    Double.parseDouble(warp_cord); // check if cord is a number
                                    System.out.println(warp_cord);
                                } catch (NumberFormatException e) {
                                    String error = "Invalid cord: " + warp_info[i];
                                    System.out.println(error);
                                    return error; // delete line at this point. if file is empty, it was an invalid
                                                  // file.
                                }
                            }

                        }

                    } else {
                        System.out.println("Invalid line: " + line);
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file.");
        }

        return "File is valid";
    }

    public void LoadLineToArray(String[] warp_info) { // loads file into array
        String[] temp_Array = new String[warp_info.length];
        for (int i = 0; i < warp_info.length; i++) { // check if array has less than 4 elements
            if (i == 0) {
                String warp_name = warp_info[i].toString().replace("\"", "");
                // System.out.println(warp_name);
                temp_Array[0] = warp_name;
            } else {
                try { // check if warp coords are actually numbers.
                    String warp_cord = warp_info[i].toString().replace("\"", "");
                    Double.parseDouble(warp_cord); // check if cord is a number
                    // System.out.println(warp_cord);
                    temp_Array[i] = warp_cord;

                } catch (NumberFormatException e) {
                    String error = "Invalid cord: " + warp_info[i];
                    System.out.println(error);

                }
            }

        }

        // Collections.addAll(warp_dict, temp_Array); // add temp array to warp_dict1
        warp_dict.add(temp_Array); // add temp array to warp_dict
        System.out.println("Loaded line into array - new warp dict: " + Arrays.toString(temp_Array)); // print temp
                                                                                                      // array
        // String[] ok =
        // Arrays.stream(warp_dict.toArray()).map(Object::toString).toArray(String[]::new);
        System.out.println(Arrays.toString(warp_dict.get(warp_dict.size() - 1))); // print warp_dict
        // im having trouble rpint array list
    }

    public void PrintArrayList() {// PrintsArrayList
        System.out.println("Printing ArrayList");
        for (int i = 0; i < warp_dict.size(); i++) {
            //System.out.println(Arrays.toString(warp_dict.get(i)));
            String[] a = warp_dict.get(i);
        }
    }

    public void GetArrayCoordinates(String arrayname){

        

        //System.err.println(result);
    }

    public String[] findWarp(String warpname) {

        //warp_dict.indexOf("String");
        for(int i=0; i < warp_dict.size()-1; i++) 
        {
            System.out.println("we reach here");
            String[] a = warp_dict.get(i);

            if (a[0].contains(warpname)) {
                System.out.println("SUCESSFUL - found "+warpname);
                System.exit(0);
            } else {
                System.err.println(a[0]);
                System.out.println("no");
            }
            
            
        }
        System.out.println("did not - found " + warpname);
        return null;
    }

    public Double[] ReturnArrayCords(String[] array){ //eventually return Array Cords as Vec3
        
        Double x = Double.parseDouble(array[1]);
        Double y = Double.parseDouble(array[2]);
        Double z = Double.parseDouble(array[3]);

        Double[] Warp_cords = {x,y,z};

        //Eventually, Vec3 warp_cords.x = "" "" ""  and return Vec3 Warp_Cords 
        return Warp_cords;
    }   

    public boolean CheckDuplicates(boolean file_check) {
        // if it finds a duplicate, return true; it will then prompt you to remove a
        // warp.
        // if file_check is true, then it will check the file for duplicates, it wil
        // re-write the second warp name and append "(1)"; then save to file
        return false;
    }

    public void SetWarp() {
        // first check if warp nbame already exists, if it does - then send message -
        // delete warp or rename your warp
        // Add to warp_dict.add(new String[] {warp_name, warp_cord_x, warp_cord_y,
        // warp_cord_z});
        // then save to file
    }

    public void DeleteWarp() {
        // Find Warp in warp_dict.getIndexOf("WarpName") and delete
        // warp.dict.get(index); then save to file
    }

    public String[] LoadWarp(String warp_name) {
        // Find Warp in warp_dict.getIndexOf("WarpName") and return
        // warp.dict.get(index); then have temp = the return, so i can do temp[1][2][3]
        // to get coordinates for warp or Array.toString(warp_dict.get(index));
        return null;
    }

    public void ArrayListToFile() {
        // write warp_dict to file
    }

    public static void SavePos(String filename, String PosName, String Cords) { // Eventually Cords will be of type Vec3
        System.out.println("Saving Pos");

        String[] Warp = { PosName, Cords };
        // String[] Warp = {PosName, Cords.getX(), Cords.getY(), Cords.getZ()};
        // //Eventually Cords will be of type Vec3

        try {
            // FileWriter myWriter = new FileWriter(filename, true); //try writing to file,
            // append set to true
            RandomAccessFile myWriter = new RandomAccessFile(filename, "rw");
            File file = new File(filename);
            // Check File
            // CheckDuplicates(Warp[0]); //checks for duplicates with Pos Name;

            // if (CheckDuplicates(Warp[0]) == true) {
            // System.out.println("Duplicate Pos Name Found, Overwriting Pos");
            // OverWriteLine();
            // } else {
            // myWriter.seek(0); //seek to beginning of file

            SeekFileEnd(filename, myWriter); // seek to end of file
            SeekBlankLine(filename, myWriter, file); // seek to end of file and add blank line if needed

            myWriter.writeBytes(Arrays.toString(Warp));
            myWriter.close();

            System.out.println("Successfully wrote to the file.");
        } catch (IOException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
    }

    public static RandomAccessFile SeekFileEnd(String filename, RandomAccessFile myWriter) {
        try {
            myWriter.seek(myWriter.length());
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
        return null;
    }

    public static boolean SeekBlankLine(String filename, RandomAccessFile myWriter, File file) {
        try {
            myWriter.seek(file.length()); // seek end of file
            int lastChar = myWriter.read(); // read last char
            if (lastChar != '\n') { // check if last char is not a newline //&& lastChar != '\r') - //not escape
                                    // char?
                myWriter.write('\n'); // write a newline if not present
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return true;
    }

}