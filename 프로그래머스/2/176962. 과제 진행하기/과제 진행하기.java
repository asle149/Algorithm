import java.io.*;
import java.util.*;

class Solution {
    public String[] solution(String[][] plans) {
        Stack<String> st = new Stack<>();
        HashMap<String, Integer> map = new HashMap<>();
        PriorityQueue<String[]> q = new PriorityQueue<>((a, b) -> (trans(a[1])-trans(b[1])));
        
        for(int i=0; i<plans.length; i++){
            map.put(plans[i][0], Integer.parseInt(plans[i][2]));
            q.offer(new String[]{plans[i][0], plans[i][1]});
        }
        
        List<String> l = new ArrayList<>();
        int cur = trans(q.peek()[1]);
        while(!map.isEmpty()){
            if(!q.isEmpty()){
                String[] arr = q.poll();
                int start = trans(arr[1]);
                while(trans(arr[1])>cur && !st.isEmpty()){
                    String str = st.pop();
                    int remain = map.get(str);
                    if(trans(arr[1])<remain+cur){
                        map.put(str, remain+cur-trans(arr[1]));
                        st.push(str);
                        cur = trans(arr[1]);
                    }else{
                        map.remove(str);
                        l.add(str);
                        cur = remain+cur;
                    }
                }
                cur = start;
                if(!q.isEmpty() && trans(q.peek()[1])<cur+map.get(arr[0])){
                    map.put(arr[0], cur+map.get(arr[0])-trans(q.peek()[1]));
                    st.push(arr[0]);
                    cur = trans(q.peek()[1]);
                }else{
                    cur = cur+map.get(arr[0]);
                    map.remove(arr[0]);
                    l.add(arr[0]);
                }
            }else{
                String str = st.pop();
                l.add(str);
                map.remove(str);
            }
        }
        
        String[] ans = new String[plans.length];
        for(int i=0; i<ans.length; i++){
            ans[i] = l.get(i);
        }
        
        return ans;
    }
    
    public static Integer trans(String str){
        String[] arr = str.split(":");
        return Integer.parseInt(arr[0])*60+Integer.parseInt(arr[1]);
    }
}