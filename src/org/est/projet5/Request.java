package org.est.projet5;

public class Request implements Comparable<Request> {

    public String studentName;
    public int clock;

    public Request(String studentName, int clock) {
        this.studentName = studentName;
        this.clock = clock;
    }

    @Override
    public int compareTo(Request other) {
        // Ordre Lamport
        if (this.clock != other.clock)
            return Integer.compare(this.clock, other.clock);

        // En cas d'égalité → ordre alphabétique
        return this.studentName.compareTo(other.studentName);
    }
}
