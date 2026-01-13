package org.example.pertcpm;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;


class ProjectActivity {
        private String actId;
        private double cost;
        private int duration;
        private int es; // Earliest Start
        private int ls; // Latest Start
        private int ef; // Earliest Finish
        private int lf; // Latest Finish
        private List<String> prevActIds;

        public ProjectActivity(String actId, double cost, int duration, int es, int ls, int ef, int lf, List<String> prevActIds) {
            this.actId = actId;
            this.cost = cost;
            this.duration = duration;
            this.es = es;
            this.ls = ls;
            this.ef = ef;
            this.lf = lf;
            this.prevActIds = prevActIds;
        }

        public String toCsvRow() {
            return String.format("%s,%.2f,%d,%d,%d,%d,%d,%s",
                    actId, cost, duration, es, ls, ef, lf, String.join(";", prevActIds));
        }
}

