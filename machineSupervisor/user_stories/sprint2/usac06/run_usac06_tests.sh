#!/bin/bash
setxkbmap pt
cd /media/sf_par/utests/sprint2/usac06
export REPO=c
make -B
make run