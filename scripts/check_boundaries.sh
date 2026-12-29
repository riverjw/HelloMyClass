#!/usr/bin/env bash
# 계층 경계 위반을 찾아 출력하고, 하나라도 있으면 실패한다
set -uo pipefail
cd app/src/main/java/com/kjw/hellomyclass

fail=0
report() { # $1 = 찾은 내용, $2 = 설명
  if [ -n "$1" ]; then
    echo "✘ $2"
    echo "$1"
    fail=1
  fi
}

report "$(grep -rn '^import \(android\|androidx\|javax\.inject\|dagger\)' domain 2>/dev/null)" \
  "domain이 안드로이드·DI를 import함"
report "$(grep -rln 'com\.kjw\.hellomyclass\.data\.db' feature ui usecase navigation reminder 2>/dev/null)" \
  "data.db를 data 밖에서 import함"
report "$(grep -rn '^import com\.kjw\.hellomyclass\.\(data\|domain\|feature\|ui\|usecase\)' navigation 2>/dev/null)" \
  "navigation이 다른 앱 패키지를 import함"
for dir in feature/*/; do
  [ -d "$dir" ] || continue
  name=$(basename "$dir")
  report "$(grep -rn '^import com\.kjw\.hellomyclass\.feature\.' "$dir" | grep -v "feature\.$name\.")" \
    "feature/${name}이 다른 feature를 import함"
done

[ "$fail" -eq 0 ] && echo "✔ 계층 경계 위반 없음"
exit "$fail"