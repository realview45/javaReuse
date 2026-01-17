package bfs;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;
public class Main {
    static StringBuilder sb = new StringBuilder();
    static List<Integer>[] list;
    static boolean[] visited;
    static int n,k;
    static int cnt=0;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine()," ");
        n = Integer.parseInt(st.nextToken());
        k = Integer.parseInt(st.nextToken());
        visited = new boolean[n];
        list = new ArrayList[n];
        for(int i=0;i<n;i++){
            list[i]=new ArrayList<>();
        }
        for(int i=0;i<n-1;i++){
            st = new StringTokenizer(br.readLine());
            int n1= Integer.parseInt(st.nextToken());
            int n2= Integer.parseInt(st.nextToken());
            list[n1].add(n2);
            list[n2].add(n1);
        }
        bfs(0);
        System.out.println(cnt);
    }
    public static void bfs(int here){
        Queue<int[]> q = new LinkedList<>();
        q.add(new int[]{here,0});
        visited[here]=true;
        while(!q.isEmpty()){
            int[] h = q.poll();
            for(int i : list[h[0]]){
                if(!visited[i]){
                    visited[i]=true;
                    if(h[1]+1==k+1) {break;}
                    q.add(new int[] {i,h[1]+1});
                }
            }
        }
    }
}
