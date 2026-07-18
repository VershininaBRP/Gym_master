package main;


import java.util.*;

public class Timetable {

    private HashMap<DayOfWeek, TreeMap<TimeOfDay, List<TrainingSession>>> timetable = new HashMap<>();

    public void addNewTrainingSession(TrainingSession trainingSession) {
        TreeMap<TimeOfDay, List<TrainingSession>> daySessions = timetable.get(trainingSession.getDayOfWeek());
        if (daySessions == null) {
            daySessions = new TreeMap<>();
            timetable.put(trainingSession.getDayOfWeek(), daySessions);
        }

        List<TrainingSession> sessionsAtTime = daySessions.get(trainingSession.getTimeOfDay());
        if (sessionsAtTime == null) {
            sessionsAtTime = new ArrayList<>();
            daySessions.put(trainingSession.getTimeOfDay(), sessionsAtTime);
        }

        sessionsAtTime.add(trainingSession);
    }

    public Collection<TrainingSession> getTrainingSessionsForDay(DayOfWeek dayOfWeek) {
        TreeMap<TimeOfDay, List<TrainingSession>> day = timetable.get(dayOfWeek);
        if (day == null) {
            return Collections.emptyList();
        }

        List<TrainingSession> allSessions = new ArrayList<>();
        for (List<TrainingSession> sessions : day.values()) {
            allSessions.addAll(sessions);
        }
        return allSessions;
    }

    public List<TrainingSession> getTrainingSessionsForDayAndTime(DayOfWeek dayOfWeek, TimeOfDay timeOfDay) {
        TreeMap<TimeOfDay, List<TrainingSession>> day = timetable.get(dayOfWeek);
        if (day == null) {
            return Collections.emptyList();
        }

        List<TrainingSession> sessions = day.get(timeOfDay);
        return sessions != null ? new ArrayList<>(sessions) : Collections.emptyList();
    }

    public List<CounterOfTrainings> getCountByCoaches() {
        HashMap<Coach, Integer> counters = new HashMap<>();
        for (TreeMap<TimeOfDay, List<TrainingSession>> day : timetable.values()) {
            for (List<TrainingSession> sessions : day.values()) {
                for (TrainingSession session : sessions) {
                    Coach coach = session.getCoach();
                    counters.put(coach, counters.getOrDefault(coach, 0) + 1);
                }
            }
        }

        List<CounterOfTrainings> result = new ArrayList<>();
        for (Map.Entry<Coach, Integer> entry : counters.entrySet()) {
            result.add(new CounterOfTrainings(entry.getKey(), entry.getValue()));
        }

        Collections.sort(result);
        return result;
    }
}
