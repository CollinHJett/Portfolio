#include <cstdlib>
#include <iostream>
#include <limits>
#include <sstream>
#include <string>
#include <vector>

using namespace std;
//This program is, for all intents and purposes, just a calculator.
//I wanted to make sure that it was polished, however, and made sure to include
//Comprehensive error checking as to "cover all bases" so to speak

//reads a whole line at a time, so what's left of a bad input can't end up answering the next question
string readLine() {
    string line;
    if(!getline(cin >> ws, line)) {
        //the input has ended (Ctrl+D / Ctrl+Z), so there is nothing left to ask
        cout << endl;
        exit(0);
    }
    return line;
}

//only true if the whole line is one value of the right type - "12abc" isn't a number and "3.7" isn't an int
template <typename T>
bool parseLine(const string& line, T& value) {
    istringstream input(line);
    string leftover;
    return input >> value && !(input >> leftover);
}

//error checking method so i dont have to manually do it every time
double promptNumber(const string& prompt) {
    while(true) {
        cout << prompt;
        double num = 0;
        if(parseLine(readLine(), num)) {
            return num;
        }
        cout << "Invalid input! Please try again." << endl;
    }
}

enum Options {
    ADD = 1,
    SUBTRACT = 2,
    MULTIPLY = 3,
    DIVIDE = 4,
    EXIT = 5
};

void Menu() {
    cout << "Welcome to the calculator!" "\n";
    cout << "1 -- Add" "\n";
    cout << "2 -- Subtract" "\n";
    cout << "3 -- Multiply" "\n";
    cout << "4 -- Divide" "\n";
    cout << "5 -- Exit" "\n";
    cout << "Please select an option (1-5): ";
}

vector<double> Results;

void Divide() {
    double num1 = promptNumber("Enter the first number: ");
    while(true){
        double num2 = promptNumber("Enter the second number: ");
        if(num2 != 0) {
            double quotient = num1 / num2;
            cout << num1 << " / " << num2 << " = " << quotient << "\n";
            Results.push_back(quotient);
            break;
        } else {
            cout << "Cannot divide by zero! Please try again.\n";
        }
    }
}

void Multiply() {
    double num1 = promptNumber("Enter the first number: ");
    double num2 = promptNumber("Enter the second number: ");
    double product = num1 * num2;
    cout << num1 << " x " << num2 << " = " << product << "\n";
    Results.push_back(product);
}

void Subtract() {
    double num1 = promptNumber("Enter the first number: ");
    double num2 = promptNumber("Enter the second number: ");
    double difference = num1 - num2;
    cout << num1 << " - " << num2 << " = " << difference << "\n";
    Results.push_back(difference);
}

void Add() {
    double num1 = promptNumber("Enter the first number: ");
    double num2 = promptNumber("Enter the second number: ");
    double sum = num1 + num2;
    cout << num1 << " + " << num2 << " = " << sum << "\n";
    Results.push_back(sum);
}

int main() {
    //show every digit a double can be trusted with, instead of rounding to 6
    cout.precision(numeric_limits<double>::digits10);
    bool selecting = true;
    while(selecting){
        Menu();
        int option = 0;
        //if the user inputs something other then an int, we don't want the program to explode
        if(!parseLine(readLine(), option)) {
            cout << "Please enter an integer!" << "\n";
        }
        else {
            switch(option) {
                case ADD:
                    Add();
                break;
                case SUBTRACT:
                    Subtract();
                break;
                case MULTIPLY:
                    Multiply();
                break;
                case DIVIDE:
                    Divide();
                break;
                case EXIT:
                    selecting = false;
                break;
                default:
                    cout << "Invalid option! Please select an integer 1-5.\n";
                break;
            }
        }
    }
    if(!Results.empty()){
        for(size_t i = 0; i < Results.size(); i++) {
            cout << "Summary of result " << (i + 1) << ": " << Results[i] << "\n";
        }
    }
    return 0;
}
