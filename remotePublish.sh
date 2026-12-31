#!/bin/bash
set -euo pipefail

#./gradlew publishAllPublicationsToZomatoRepository --no-configuration-cache


./gradlew :sushi-core:publishAllPublicationsToZomatoRepository --no-configuration-cache
./gradlew :sushi-compose-core:publishAllPublicationsToZomatoRepository --no-configuration-cache
./gradlew :sushi-compose:publishAllPublicationsToZomatoRepository --no-configuration-cache
./gradlew :sushi-compose-wear:publishAllPublicationsToZomatoRepository --no-configuration-cache
