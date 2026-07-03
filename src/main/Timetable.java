package main;


import java.util.*;

public class Timetable {

    private HashMap<DayOfWeek, TreeMap<TimeOfDay, TrainingSession>> timetable = new HashMap<>();

    public void addNewTrainingSession(TrainingSession trainingSession) {
        if (!timetable.containsKey(trainingSession.getDayOfWeek())) {
            timetable.put(trainingSession.getDayOfWeek(), new TreeMap<>());
        }
        timetable.get(trainingSession.getDayOfWeek()).put(trainingSession.getTimeOfDay(), trainingSession);
    }

    public Collection<TrainingSession> getTrainingSessionsForDay(DayOfWeek dayOfWeek) {
        TreeMap<TimeOfDay, TrainingSession> day = timetable.get(dayOfWeek);
        if (day == null) {
            return Collections.emptyList();
        }
        return day.values();
    }

    public TrainingSession getTrainingSessionsForDayAndTime(DayOfWeek dayOfWeek, TimeOfDay timeOfDay) {
        TreeMap<TimeOfDay, TrainingSession> day = timetable.get(dayOfWeek);
        if (day == null) {
            return null;
        }
        return day.get(timeOfDay);
    }

    public List<CounterOfTrainings> getCountByCoaches() {
        HashMap<Coach, Integer> counters = new HashMap<>();
        for (TreeMap<TimeOfDay, TrainingSession> day : timetable.values()) {
            for (TrainingSession session : day.values()) {
                Coach coach = session.getCoach();
                if (counters.containsKey(coach)) {
                    counters.put(coach, counters.get(coach) + 1);
                } else {
                    counters.put(coach, 1);
                }
            }
        }

        List<CounterOfTrainings> result = new ArrayList<>();
        for (Coach coach : counters.keySet()) {
            result.add(new CounterOfTrainings(coach, counters.get(coach)));
        }

        Collections.sort(result);

        return result;
    }
}
