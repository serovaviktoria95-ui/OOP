package ru.nsu.vserova.task141;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GradeBookTest {

    @Test
    void testAverageGrade() {
        final GradeBook book = new GradeBook(FinancialType.BUDGET);
        Semester semester = new Semester(1);

        semester.addRecord(new GradeRecord(
                ExamType.EXAM, Grades.EXCELLENT, true));
        semester.addRecord(new GradeRecord(
                ExamType.EXAM, Grades.GOOD, true));
        semester.addRecord(new GradeRecord(
                ExamType.TEST, Grades.PASSED, true));
        semester.addRecord(new GradeRecord(
                ExamType.EXAM, null, true));

        book.addSemester(semester);

        assertEquals(4.5, book.averageGrade(), 0.001);
    }

    @Test
    void testCanChangeFinancialType() {
        final GradeBook book = new GradeBook(FinancialType.PAID);

        Semester first = new Semester(1);
        first.addRecord(new GradeRecord(
                ExamType.EXAM, Grades.GOOD, true));
        first.setCompleted(true);

        Semester second = new Semester(2);
        second.addRecord(new GradeRecord(
                ExamType.EXAM, Grades.EXCELLENT, true));
        second.setCompleted(true);

        book.addSemester(first);
        book.addSemester(second);

        assertTrue(book.canChangeFinancialType());
    }

    @Test
    void testCanGetHonorDiploma() {
        final GradeBook book = new GradeBook(FinancialType.BUDGET);
        for (int i = 1; i < 8; i++) {
            book.addSemester(new Semester(i));
        }
        Semester semester = new Semester(8);

        semester.addRecord(new GradeRecord(
                ExamType.EXAM, Grades.EXCELLENT, true));
        semester.addRecord(new GradeRecord(
                ExamType.EXAM, Grades.EXCELLENT, true));
        semester.addRecord(new GradeRecord(
                ExamType.EXAM, Grades.GOOD, true));
        semester.addRecord(new GradeRecord(
                ExamType.QUALIFYING_WORK, Grades.EXCELLENT, true));
        semester.addRecord(new GradeRecord(
                ExamType.TEST, Grades.PASSED, true));

        book.addSemester(semester);

        assertTrue(book.canGetHonorDiploma());
    }

    @Test
    void testHonorDiplomaWithSatisfiedGrade() {
        final GradeBook book = new GradeBook(FinancialType.BUDGET);
        Semester semester = new Semester(1);

        semester.addRecord(new GradeRecord(
                ExamType.EXAM, Grades.SATISFIED, true));

        book.addSemester(semester);

        assertFalse(book.canGetHonorDiploma());
    }

    @Test
    void testHonorDiplomaForecast() {
        final GradeBook book = new GradeBook(FinancialType.BUDGET);

        Semester first = new Semester(1);
        first.addRecord(new GradeRecord(
                ExamType.EXAM, Grades.EXCELLENT, true));
        first.addRecord(new GradeRecord(
                ExamType.EXAM, Grades.GOOD, true));

        Semester second = new Semester(2);
        second.addRecord(new GradeRecord(
                ExamType.EXAM, null, true));

        Semester eighth = new Semester(8);
        eighth.addRecord(new GradeRecord(
                ExamType.QUALIFYING_WORK, null, true));

        book.addSemester(first);
        book.addSemester(second);
        for (int i = 3; i < 8; i++) {
            book.addSemester(new Semester(i));
        }
        book.addSemester(eighth);

        assertTrue(book.canGetHonorDiploma());
    }

    @Test
    void testCanGetIncreasedScholarship() {
        final GradeBook book = new GradeBook(FinancialType.BUDGET);
        Semester semester = new Semester(1);

        semester.addRecord(new GradeRecord(
                ExamType.EXAM, Grades.EXCELLENT, true));
        semester.addRecord(new GradeRecord(
                ExamType.TEST, Grades.PASSED, true));
        semester.setCompleted(true);

        book.addSemester(semester);
        book.addSemester(new Semester(2));

        assertTrue(book.canGetIncreasedScholarship());
    }
}