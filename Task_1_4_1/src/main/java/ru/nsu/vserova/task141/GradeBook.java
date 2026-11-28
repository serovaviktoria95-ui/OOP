package ru.nsu.vserova.task141;

import java.util.ArrayList;
import java.util.stream.IntStream;
import java.util.List;

/** Основной класс работы с зачетной книжкой. */
public class GradeBook {
    private final List<Semester> semesters;
    private final FinancialType financialType;
    private int currentSemester;
    private static final int MAX_SEMESTERS = 8;

    /** Создать пустую зачетную книжку. */
    public GradeBook(FinancialType financialType) {
        this.semesters = new ArrayList<>();
        this.financialType = financialType;
        this.currentSemester = 1;
    }

    /** Добавить новый семестр. */
    public void addSemester(Semester semester) {
        semesters.add(semester);
    }

    /** Перейти к следующему семестру. */
    public void nextSemester() {
        if (currentSemester >= MAX_SEMESTERS) {
            throw new IllegalStateException("Достигнут последний семестр");
        }
        currentSemester++;
    }

    /** Текущий средний балл за время обучения. */
    public double averageGrade() {
        return semesters.stream()
                .flatMap(semester -> semester.getRecords().stream())
                .map(GradeRecord::getGrade)
                .filter(grade -> grade != null && grade.isNumeric())
                .mapToInt(Grades::getValue)
                .average()
                .orElse(0.0);
    }

    /** Возможность перевода с платной основы на бюджетную. */
    public boolean canChangeFinancialType() {
        if (financialType == FinancialType.BUDGET) {
            return false;
        }

        List<Semester> lastSemesters = IntStream
                .range(0, semesters.size())
                .mapToObj(i -> semesters.get(semesters.size() - 1 - i))
                .filter(Semester::isCompleted)
                .limit(2)
                .toList();

        return lastSemesters.size() == 2
                && lastSemesters.stream()
                .flatMap(semester -> semester.getRecords().stream())
                .filter(record -> record.getExamType() == ExamType.EXAM
                        || record.getExamType() == ExamType.DIFFERENTIATED_TEST)
                .allMatch(record -> record.getGrade() == Grades.GOOD
                        || record.getGrade() == Grades.EXCELLENT);
    }

    /** Возможность получить красный диплом. */
    public boolean canGetHonorDiploma() {
        List<GradeRecord> records = semesters.stream()
                .flatMap(semester -> semester.getRecords().stream())
                .toList();

        boolean hasBadGrades = records.stream()
                .anyMatch(record ->
                        (record.getExamType() == ExamType.QUALIFYING_WORK
                                && record.getGrade() != Grades.EXCELLENT
                                && record.getGrade() != null)
                                || ((record.getExamType() == ExamType.DIFFERENTIATED_TEST
                                || record.getExamType() == ExamType.EXAM)
                                && (record.getGrade() == Grades.UNSATISFIED
                                || record.getGrade() == Grades.SATISFIED
                                || record.getGrade() == Grades.NOT_PASSED)));

        if (hasBadGrades) {
            return false;
        }

        List<GradeRecord> finalRecords = records.stream()
                .filter(record -> record.getExamType() != ExamType.TEST)
                .filter(GradeRecord::isFinalAssessment)
                .toList();

        long cnt = finalRecords.size();

        long excellent = finalRecords.stream()
                .filter(record -> record.getGrade() == Grades.EXCELLENT)
                .count();

        long remaining = finalRecords.stream()
                .filter(record -> record.getGrade() == null)
                .count();

        return cnt != 0 && (double) (excellent + remaining) / cnt >= 0.75;
    }

    /** Возможность получения повышенной стипендии. */
    public boolean canGetIncreasedScholarship() {
        if (financialType == FinancialType.PAID) {
            return false;
        }

        return semesters.stream()
                .filter(semester -> semester.getNum() == currentSemester - 1)
                .findFirst()
                .filter(Semester::isCompleted)
                .map(semester -> semester.getRecords().stream()
                        .map(GradeRecord::getGrade)
                        .allMatch(grade -> grade == Grades.EXCELLENT
                                || grade == Grades.PASSED))
                .orElse(false);
    }
}
