class Solution {
    public String simplifyPath(String path) {
        
        Stack<String> stack = new Stack<>();

        String[] parts = path.split("/");

        for(String part: parts){

            if(part.equals("") || part.equals(".")){
                continue;
            }else if(part.equals("..")){
                if(!stack.isEmpty()){
                    stack.pop();
                }
            }else{
                stack.push(part);
            }
        }

        StringBuilder str = new StringBuilder();

        for(String dir: stack){
            str.append("/");
            str.append(dir);
        }

        if(str.length() == 0){
            return "/";
        }

        return str.toString();


    }
}