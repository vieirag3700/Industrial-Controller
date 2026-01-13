#!/bin/bash
setxkbmap pt
cd /media/sf_shared/utests/sprint2/usac02
export REPO=user_stories
make -B
make run