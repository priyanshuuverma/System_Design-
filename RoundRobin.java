import java.util.*;

class LoadBalancer{
    private List<String> server;
    private int index;
    
    public LoadBalancer(List<String> server)
    {
        this.server = new ArrayList<>(server);
        this.index = 0;
    }
    
    public String getNextServer()
    {
        String nextServer = server.get(index);
        index = (index + 1)%server.size();
        return nextServer;
    
    }
}
class Main{
     public static void main(String[] args){
        List<String> listServer = new ArrayList<>();
         listServer.add("Server1");
         listServer.add("Server2");
         listServer.add("Server3");
         listServer.add("Server4");
        
        LoadBalancer loadBalancer = new LoadBalancer(listServer);
        for(int i =0; i<100; i++){
            String nextServer = loadBalancer.getNextServer();
            System.out.println("Request " + (i+1) + " Routed to:" + nextServer);
        }
    }
}

import java.util.*;

class LoadBalancer{
    private List<String> server;
    private int index;
    
    public LoadBalancer(List<String> server)
    {
        this.server = new ArrayList<>(server);
        this.index = 0;
    }
    
    public String getNextServer()
    {
        String nextServer = server.get(index);
        index = (index + 1)%server.size();
        return nextServer;
    
    }
}
class Main{
     public static void main(String[] args){
        List<String> listServer = new ArrayList<>();
         listServer.add("Server1");
         listServer.add("Server2");
         listServer.add("Server3");
         listServer.add("Server4");
        
        LoadBalancer loadBalancer = new LoadBalancer(listServer);
        for(int i =0; i<100; i++){
            String nextServer = loadBalancer.getNextServer();
            System.out.println("Request " + (i+1) + " Routed to:" + nextServer);
        }
    }
}
