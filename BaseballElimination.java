/* *****************************************************************************
 *  Name:
 *  Date:
 *  Description:
 **************************************************************************** */

import edu.princeton.cs.algs4.FlowEdge;
import edu.princeton.cs.algs4.FlowNetwork;
import edu.princeton.cs.algs4.FordFulkerson;
import edu.princeton.cs.algs4.In;
import edu.princeton.cs.algs4.StdOut;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;

public class BaseballElimination {
    private int teamNumber;
    private Team team;
    private HashMap<String, Integer[]> hashmap;
    private HashMap<Integer, String> teamArray;
    private String simpleCheck;
    private FordFulkerson fordfolkerson;
    private HashMap<String, FordFulkerson> fordFulkersonHashMap;

    public BaseballElimination(
            String filename)// create a baseball division from given filename in format specified below
    {
        if (filename == null)
            throw new IllegalArgumentException();
        In in = new In(filename);
        this.teamNumber = in.readInt();
        // System.out.println(teamNumber);
        String line;
        hashmap = new HashMap<>();
        int index = 0;
        // allTeams = new ArrayList<String>();
        this.teamArray = new HashMap<>();
        while (in.hasNextLine()) {
            line = in.readLine();
            if (line.isEmpty())
                continue;
            // System .out.println(line);
            String[] team = line.trim().split("\\s+");
            // System.out.println("this is team" + Arrays.toString(team));
            Integer[] array = new Integer[team.length];
            String name = team[0];
            int wins = Integer.parseInt(team[1]);
            int losses = Integer.parseInt(team[2]);
            int toplay = Integer.parseInt(team[3]);
            int G_ij;

            this.team = new Team(name, index, wins, losses, toplay);
            teamArray.put(this.team.id, this.team.name);
            // System.out.println(this.team.toString());
            array[0] = index;
            index++;
            array[1] = this.team.wins;
            array[2] = this.team.losses;
            array[3] = this.team.toPlay;
            // System.out.println("this is GGGGGG" + Arrays.toString(array));
            int index0 = 0;
            for (int i = 4; i < array.length; i++) {
                G_ij = Integer.parseInt(team[i]);
                array[i] = G_ij;
            }
            // System.out.println("this is GGGGGG" + Arrays.toString(array));
            hashmap.put(team[0], array);
            // simpleCheck = null;
            // allTeams.add(team[0]);
/*
            int j = 0;
            while (j < teamNumber) {

                int matchNum = 0;
                ArrayList<Match> matches = new ArrayList();
                for (int i = 0; i < teamNumber; i++)
                    for (int k = i + 1; k < teamNumber; k++) {
                        if (i == j || k == j)
                            continue;
                        Match match = new Match(i, k);
                        matchNum++;
                        matches.add(match);
                        System.out.println(matchNum);
                    }
                System.out.println(matches.toString());

                int s = matchNum + teamNumber;
                int t = matchNum + teamNumber + 1;
                FlowNetwork flownet = new FlowNetwork(matchNum + 2 + teamNumber);
                for (int i = 0; i < teamNumber; i++) {
                    if (i == j)
                        continue;
                    String teamj_Name = teamArray.get(j);
                    String teami_Name = teamArray.get(i);
                    int win_j = this.wins(teamj_Name);
                    int rest_j = this.remaining(teamj_Name);
                    int win_i = this.wins(teami_Name);
                    int capacity = win_j + rest_j - win_i;
                    FlowEdge edge = new FlowEdge(i, t, capacity);
                    flownet.addEdge(edge);
                }
                int I;
                int J;
                int indexx = 0;
                HashMap<Integer, Match> matchHashMap = new HashMap<>();
                for (int i = teamNumber; i < flownet.V() - 2; i++) {
                    Match m = matches.get(indexx);
                    matchHashMap.put(i, m);
                    if (indexx < matchNum - 1)
                        indexx++;
                    I = m.i;
                    J = m.j;
                    String teamj_Name = teamArray.get(J);
                    String teami_Name = teamArray.get(I);
                    int capa = this.against(teamj_Name, teami_Name);
                    FlowEdge e = new FlowEdge(s, i, capa);
                    flownet.addEdge(e);

                    Double capacity_M_T = Double.POSITIVE_INFINITY;
                    FlowEdge edge_M_t = new FlowEdge(i, I, capacity_M_T);
                    flownet.addEdge(edge_M_t);
                    FlowEdge edge_M_T2 = new FlowEdge(i, J, capacity_M_T);
                    flownet.addEdge(edge_M_T2);
                }
                System.out.println("fffffff" + matchHashMap.values().toString());
                System.out.println("fffffff" + flownet.toString());
                FordFulkerson ff = new FordFulkerson(flownet, s, t);
                j++;
            }


        }
*/
        }
    }

    private class Match {
        public int i;
        public int j;

        public Match(int i, int j) {
            this.i = i;
            this.j = j;
        }

        public String toString() {

            String ii = "(" + this.i + this.j + ")";
            return ii;
        }
    }

    private class Team {
        public String name;
        public int id;
        private int wins;
        private int losses;
        private int toPlay;


        public Team(String name, int id, int wins, int loss, int toPlay) {
            this.name = name;
            this.id = id;
            this.wins = wins;
            this.losses = loss;
            this.toPlay = toPlay;
        }

        public String toString() {

            return String.format("(%s %d %d %d %d)", name, id, wins, losses, toPlay);
        }
    }


    public int numberOfTeams()// number of teams
    {
        return this.teamNumber;
    }

    public Iterable<String> teams()// all teams
    {
        Iterable<String> teams = new Iterable<String>() {
            public Iterator<String> iterator() {
                return hashmap.keySet().iterator();
                // return allTeams.iterator();
            }
        };
        return teams;
    }

    public int wins(String team)// number of wins for given team
    {
        if (team == null)
            throw new IllegalArgumentException();
        if (!hashmap.containsKey(team))
            throw new IllegalArgumentException("the team is not on the champions");
        Integer[] s = this.hashmap.get(team);
        return s[1];
    }

    public int losses(String team)// number of losses for given team
    {
        if (team == null)
            throw new IllegalArgumentException();
        if (!hashmap.containsKey(team))
            throw new IllegalArgumentException("the team is not on the champions");
        Integer[] s = this.hashmap.get(team);
        return s[2];
    }

    public int remaining(String team)// number of remaining games for given team
    {
        if (team == null)
            throw new IllegalArgumentException();
        if (!hashmap.containsKey(team))
            throw new IllegalArgumentException("the team is not on the champions");
        Integer[] s = this.hashmap.get(team);
        return s[3];
    }

    public int against(String team1,
                       String team2)// number of remaining games between team1 and team2
    {
        if (team1 == null)
            throw new IllegalArgumentException();
        if (!hashmap.containsKey(team1))
            throw new IllegalArgumentException("the team is not on the champions");
        if (team2 == null)
            throw new IllegalArgumentException();
        if (!hashmap.containsKey(team2))
            throw new IllegalArgumentException("the team is not on the champions");

        int against = 0;
        Integer[] t1 = this.hashmap.get(team1);
        Integer[] t2 = this.hashmap.get(team2);
        int t1_id = t1[0];
        int t2_id = t2[0];
        // System.out.println("DDDDDDDD" + t1_id);
        // System.out.println("DDDDDDDD" + t2_id);
        // System.out.println("GGGGGGGG" + Arrays.toString(t1));
        // System.out.println("GGGGGGGG" + Arrays.toString(t2));

        if (Objects.equals(t1[t2_id + 4], t2[t1_id + 4]))
            return t1[t2_id + 4];

        return against;
    }

    public boolean isEliminated(String team)// is given team eliminated?
    {
        if (team == null)
            throw new IllegalArgumentException();
        if (!hashmap.containsKey(team))
            throw new IllegalArgumentException("the team is not on the champions");

        Integer[] array = hashmap.get(team);
        int team_j_id = array[0];
        int win_j = this.wins(team);
        int rest_j = this.remaining(team);

        if (simpleCheck(team) != null)
            return true;

        int j = team_j_id;
        int matchNum = 0;
        ArrayList<Match> matches = new ArrayList();
        for (int i = 0; i < teamNumber; i++)
            for (int k = i + 1; k < teamNumber; k++) {
                if (i == j || k == j)
                    continue;
                Match match = new Match(i, k);
                matchNum++;
                matches.add(match);
            }
        // System.out.println(matches.toString());
        // System.out.println(matchNum);
        int s = matchNum + teamNumber;
        int t = matchNum + teamNumber + 1;
        FlowNetwork flownet = new FlowNetwork(matchNum + 2 + teamNumber);
        for (int i = 0; i < teamNumber; i++) {
            if (i == j)
                continue;
            String teamj_Name = teamArray.get(j);
            String teami_Name = teamArray.get(i);
            int win_jj = this.wins(teamj_Name);
            int rest_jj = this.remaining(teamj_Name);
            int win_i = this.wins(teami_Name);
            int capacity = win_jj + rest_jj - win_i;
            FlowEdge edge = new FlowEdge(i, t, capacity);
            flownet.addEdge(edge);
        }
        int I;
        int J;
        int indexx = 0;
        HashMap<Integer, Match> matchHashMap = new HashMap<>();
        int total_rest_game = 0;
        for (int i = teamNumber; i < flownet.V() - 2; i++) {
            Match m = matches.get(indexx);
            matchHashMap.put(i, m);
            if (indexx < matchNum - 1)
                indexx++;
            I = m.i;
            J = m.j;
            String teamj_Name = teamArray.get(J);
            String teami_Name = teamArray.get(I);
            int capa = this.against(teamj_Name, teami_Name);
            total_rest_game += capa;
            FlowEdge e = new FlowEdge(s, i, capa);
            flownet.addEdge(e);

            Double capacity_M_T = Double.POSITIVE_INFINITY;
            FlowEdge edge_M_t = new FlowEdge(i, I, capacity_M_T);
            flownet.addEdge(edge_M_t);
            FlowEdge edge_M_T2 = new FlowEdge(i, J, capacity_M_T);
            flownet.addEdge(edge_M_T2);
        }
        // System.out.println("fffffff" + matchHashMap.values().toString());
        // System.out.println("fffffff" + flownet.toString());
        FordFulkerson ff = new FordFulkerson(flownet, s, t);
        this.fordfolkerson = ff;
        this.fordFulkersonHashMap = new HashMap<>();
        fordFulkersonHashMap.put(team, ff);
        boolean isEliminted = false;
        if (ff.value() < total_rest_game)
            isEliminted = true;
        return isEliminted;
    }

    private String simpleCheck(String team) {
        Integer[] array = hashmap.get(team);
        int team_j_id = array[0];
        int win_j = this.wins(team);
        int rest_j = this.remaining(team);

        for (int i = 0; i < teamNumber; i++) {
            if (i == team_j_id)
                continue;
            String team_i_name = teamArray.get(i);
            int win_i = this.wins(team_i_name);
            if (win_j + rest_j < win_i) {
                this.simpleCheck = team_i_name;
                return team_i_name;
            }
        }
        return null;
    }

    public Iterable<String> certificateOfElimination(
            String team)// subset R of teams that eliminates given team; null if not eliminated
    {
        if (team == null)
            throw new IllegalArgumentException();
        if (!hashmap.containsKey(team))
            throw new IllegalArgumentException("the team is not on the champions");

        if (!this.isEliminated(team))
            return null;
        final ArrayList<FordFulkerson> ff = new ArrayList<>();
        if (simpleCheck(team) == null)
            ff.add(this.fordFulkersonHashMap.get(team));
        Iterable<String> subset = new Iterable<String>() {


            public Iterator<String> iterator() {
                ArrayList<String> incut_team = new ArrayList<String>();
                ArrayList<String> incut_team1 = new ArrayList<String>();
                if (simpleCheck(team) != null) {
                    incut_team1.add(simpleCheck);
                    return incut_team1.iterator();
                }
                for (int i = 0; i < teamNumber; i++)
                    if (ff.get(0).inCut(i) && !incut_team.contains(teamArray.get(i)))
                        incut_team.add(teamArray.get(i));
                return incut_team.iterator();
            }
        };
        return subset;
    }

    public static void main(String[] args) {
        BaseballElimination division = new BaseballElimination(args[0]);
        for (String team : division.teams()) {
            if (division.isEliminated(team)) {
                StdOut.print(team + " is eliminated by the subset R = { ");
                for (String t : division.certificateOfElimination(team)) {
                    StdOut.print(t + " ");
                }
                StdOut.println("}");
            }
            else {
                StdOut.println(team + " is not eliminated");
            }
        }
    }

}

