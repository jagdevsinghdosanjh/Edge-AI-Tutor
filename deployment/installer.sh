#!/bin/bash
sudo apt update
sudo apt install python3 python3-pip -y
pip3 install -r deployment/requirements.txt
echo “Installation complete.”