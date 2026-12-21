package org.ashish.learning.Interfaces.Closeable;


import java.io.Closeable;

class Connection implements Closeable{

    void send(){
        System.out.println("Sending Data");
    }

    public void close(){
        System.out.println("Connection Closed");
    }
}

public class CloseableInterfaceDemo {

    static void main() {

        try(Connection con = new Connection()){
            con.send();
        }
    }

}
