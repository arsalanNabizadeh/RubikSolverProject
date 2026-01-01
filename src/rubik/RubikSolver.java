package rubik;

import cs.min2phase.Search;

public class RubikSolver {

    private final Search search;

    public RubikSolver() {
        this.search = new Search();
    }


    public String solve(String cubeState) {
        // maxDepth = 21  ,  timeOut = عدد بزرگ برای جلوگیری از timeout
        return search.solution(cubeState, 21, 100000000, 0, 0);
    }
}
