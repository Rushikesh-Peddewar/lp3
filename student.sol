// SPDX-License-Identifier: UNLICENSED

pragma solidity ^0.8.0;

contract StudentData {

    struct Student {
        string name;
        uint rollno;
    }

    Student[] public studentarr;

    function addStudent(string memory name, uint rollno) public {
        for (uint i = 0; i < studentarr.length; i++) {
            if (studentarr[i].rollno == rollno) {
                revert("Student already exists");
            }
        }
        studentarr.push(Student(name, rollno));
    }

    // Update the name of the student with the given roll number
    function updateStudent(uint rollno, string memory newName) public {
        for (uint i = 0; i < studentarr.length; i++) {
            if (studentarr[i].rollno == rollno) {
                studentarr[i].name = newName;
                return;
            }
        }
        revert("Student not found");
    }

    // Remove the student with the given roll number
    function removeStudent(uint rollno) public {
        for (uint i = 0; i < studentarr.length; i++) {
            if (studentarr[i].rollno == rollno) {
                // Shift every later element one place left
                for (uint j = i; j < studentarr.length - 1; j++) {
                    studentarr[j] = studentarr[j + 1];
                }
                studentarr.pop(); // delete the duplicated last element
                return;
            }
        }
        revert("Student not found");
    }

    function getStudentLength() public view returns (uint) {
        return studentarr.length;
    }

    function displayAllStudents() public view returns (Student[] memory) {
        return studentarr;
    }

    function getStudentByIndex(uint idx) public view returns (Student memory) {
        require(idx < studentarr.length, "index out of bounds");
        return studentarr[idx];
    }

    fallback() external payable { }
    receive() external payable { }
}