#!/bin/bash
setxkbmap pt
cd /media/sf_shared/utests/sprint2/usac04
export REPO=c
make -B
make run

