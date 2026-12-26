package com.practice.studentbatch.batch.writer;

import com.practice.studentbatch.entity.StudentResult;

public class Csv {
  public static String quote(String value) {
    return "\"" + value.replace("\"", "\"\"") + "\"";
  }

  public static String result(StudentResult r) {
    return r.getStudentId()
        + ","
        + quote(r.getStudentName())
        + ","
        + r.getMaths()
        + ","
        + r.getPhysics()
        + ","
        + r.getChemistry()
        + ","
        + r.getTotalMarks()
        + ","
        + r.getPercentage()
        + ","
        + r.getGrade()
        + ","
        + r.getResultStatus();
  }
}
