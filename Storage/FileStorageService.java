package LibraryManagementSystem.Storage;

import LibraryManagementSystem.Service.BookIssueService;

import java.io.*;

public class FileStorageService {

    public void saveSystemStatus() throws IOException {
        ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("issueDb.ser"));
        oos.writeObject(BookIssueService.issueDb);
    }

    public Object loadSystemStatus() throws ClassNotFoundException, FileNotFoundException, IOException{
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream("issueDb.ser"));
        return ois.readObject();
    }


}
