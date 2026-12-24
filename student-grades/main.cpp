#include <cstdlib>
#include <iostream>
#include <sstream>
#include <string>
#include <utility>
#include <vector>
#include "Student.h"

std::vector<Student> studentGrades;
int numStudents;

//reads a whole line, so a full name like "John Smith" stays together
std::string promptLine(const std::string& prompt) {
    std::cout << prompt;
    std::string line;
    if(!std::getline(std::cin >> std::ws, line)) {
        //the input has ended (Ctrl+D / Ctrl+Z), so there is nothing left to ask
        std::cout << std::endl;
        std::exit(0);
    }
    return line;
}

//keeps asking until the user types a whole number that isn't below the minimum
int promptInt(const std::string& prompt, int minimum) {
    while(true) {
        std::istringstream input(promptLine(prompt));
        int number = 0;
        std::string leftover;
        //the number has to be the only thing on the line, so "89.5" doesn't count as 89
        if(input >> number && !(input >> leftover) && number >= minimum) {
            return number;
        }
        std::cout << "Please enter a whole number, " << minimum << " or higher." << std::endl;
    }
}

double calcAverage() {
    double totalGrade = 0.0;
    for(int i = 0; i < numStudents; i++) {
        totalGrade += studentGrades[i].getGrade();
    }
    double avgGrade = totalGrade / numStudents;
    std::cout << "Average grade: " << avgGrade << std::endl;
    return avgGrade;
}

//returns the names of the students with the highest and the lowest grade
std::pair<std::string, std::string> findHighestAndLowest() {
    if(studentGrades.empty()) {
        std::cout << "Student data does not exist!" << std::endl;
        return {};
    }
    Student highestGrade = studentGrades[0];
    Student lowestGrade = studentGrades[0];
    for(const auto &student : studentGrades) {
        if (student.getGrade() > highestGrade.getGrade()) highestGrade = student;
        if (student.getGrade() < lowestGrade.getGrade()) lowestGrade = student;
    }

    return std::make_pair(highestGrade.getName(), lowestGrade.getName());
}


int main() {
    //declaring the number of students
    numStudents = promptInt("How many students are in your class? ", 1);

    for(int i = 0; i < numStudents; i++) {

        std::string name = promptLine("Enter name for student " + std::to_string(i+1) + ": ");
        int grade = promptInt("Enter grade for student " + std::to_string(i+1) + ": ", 0);
        studentGrades.emplace_back(name, grade);

    }

    for(int i = 0; i < numStudents; i++){
        std::cout << "Name: " << studentGrades[i].getName() << ", Grade: " << studentGrades[i].getGrade() << std::endl;
    }

    calcAverage();
    auto [highestGrade, lowestGrade] = findHighestAndLowest();
    std::cout << "Student with highest grade: " << highestGrade << std::endl;
    std::cout << "Student with lowest grade: " << lowestGrade << std::endl;

}
