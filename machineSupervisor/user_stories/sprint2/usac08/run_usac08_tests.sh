#!/bin/bash
setxkbmap pt
cd /media/sf_shared/utests/sprint2/usac08
export REPO=user_stories
make -B
make run