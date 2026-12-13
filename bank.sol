// SPDX-License-Identifier: UNLICENSED

pragma solidity ^0.8.0;

contract Bank{
    // Deposit
    //Withdraw
    // showbalance

    uint256 balance=0;
    address public accOwner;

    constructor(){
        accOwner= msg.sender;
    }

    function deposit() public payable {
        require(accOwner == msg.sender, "YOU ARE not acc owner");
        require(msg.value > 0, "balance must be greater than 0");
        balance+=msg.value;
    }

    function withdraw() public payable {
        require(accOwner==msg.sender, "you are not acc owner");
        require(msg.value > 0, "withdrawal must be greater than 0");
        balance -= msg.value;
    }

    function showbalance() public view returns(uint256){
        require(accOwner==msg.sender, "you are not acc owner");
        return balance;
    }
}