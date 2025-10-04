import java.util.*;
class WRR{
    private List<Server> servers;
    private int index;
    private int totalWeight;
    private Random random;
    private int[] cumulativeWeight;
    
    public WRR(List<Server> servers){
        this.servers = new ArrayList<>(servers);
        this.totalWeight = calculateTotalWeight(servers);
        this.cumulativeWeight = calculateCumulativeWeight(servers);
        this.index = 0;
        this.random = new Random();
    }
    
    public int calculateTotalWeight(List<Server> servers){
        int totalweight = 0;
        for(Server server : servers){
            totalweight += server.getWeight();
            
        }  
        return totalweight;
    }
    public int[] calculateCumulativeWeight(List<Server> servers){
        l
        }
        
        return cw;
    }
    public Server getNextServer(){
        int randomValue = random.nextInt(totalWeight);
        for(int i=0; i<cumulativeWeight.length; i++){
            if(randomValue < cumulativeWeight[i]){
                index = i;
                break;
            }
        }
        return servers.get(index);
    }
    static class Server{
        private String name;
        private int weight;
        
        public Server(String name, int weight){
            this.name = name;
            this.weight = weight;
        }
        public int getWeight(){
            return weight;
        }
        public String getName(){
            return name;
        }
    }   
}
class Main{
    public static void main(String[] args){
        List<WRR.Server> serverList = new ArrayList<>();
        serverList.add(new WRR.Server("server0", 4));
        serverList.add(new WRR.Server("server1", 3));
        serverList.add(new WRR.Server("server2", 2));
        serverList.add(new WRR.Server("server3", 1));
         int s0 =0;
            int s1 =0;
            int s2 =0;
            int s3 = 0;
        WRR balancer = new WRR(serverList);
        for(int i=0; i<100; i++){
           
               WRR.Server nextServer = balancer.getNextServer();
        System.out.println("Request " + (i+1) + " is Routed to:" + nextServer.getName());
            if(nextServer.getName().equals("server0")) s0++;
            if(nextServer.getName().equals("server1")) s1++;
            if(nextServer.getName().equals("server2")) s2++;
            if(nextServer.getName().equals("server3")) s3++;
        }
        System.out.println("S0: " +s0+ " S1: "+ s1 + " S2: " + s2+ " S3: "+ s3);
    }
}
