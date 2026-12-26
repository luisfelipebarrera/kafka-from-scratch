
# Docker Commands Guide

Check mongo db

```bash
docker exec -it kafka-from-scratch-mongodb mongosh -u mongo_admin -p MySecurePassword123! --authenticationDatabase admin
use kafka_from_scratch
show collections
```