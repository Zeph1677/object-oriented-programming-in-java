#!/bin/bash

cd "$(dirname "$0")"

if [ -f submission.zip ]; then
  old=$(date +%s)
  echo "Back up old submission as submission-${old}\n"
  mv submission.zip submission-${old}.zip
fi

zip -r submission.zip src/*
