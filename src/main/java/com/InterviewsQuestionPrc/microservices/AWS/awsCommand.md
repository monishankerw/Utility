
### 1. **AWS Elastic Beanstalk (EBS) Commands**

- **Create an application**:
  ```bash
  aws elasticbeanstalk create-application --application-name <application-name> --description "<description>"
  ```

- **Create an environment**:
  ```bash
  aws elasticbeanstalk create-environment --application-name <application-name> --environment-name <env-name> --solution-stack-name "64bit Amazon Linux 2 v3.3.0 running Corretto 11" --version-label <version-label>
  ```

- **Update an environment**:
  ```bash
  aws elasticbeanstalk update-environment --environment-name <env-name> --version-label <new-version-label>
  ```

- **Deploy a new version of an application**:
  ```bash
  aws elasticbeanstalk create-application-version --application-name <application-name> --version-label <version-label> --source-bundle S3Bucket=<bucket-name>,S3Key=<key>
  ```

- **Terminate an environment**:
  ```bash
  aws elasticbeanstalk terminate-environment --environment-name <env-name>
  ```

- **List all environments**:
  ```bash
  aws elasticbeanstalk describe-environments
  ```

### 2. **AWS EC2 Commands**

- **Launch a new EC2 instance**:
  ```bash
  aws ec2 run-instances --image-id <ami-id> --count 1 --instance-type <instance-type> --key-name <key-name> --security-group-ids <security-group-id> --subnet-id <subnet-id>
  ```

- **Stop an EC2 instance**:
  ```bash
  aws ec2 stop-instances --instance-ids <instance-id>
  ```

- **Start an EC2 instance**:
  ```bash
  aws ec2 start-instances --instance-ids <instance-id>
  ```

- **Terminate an EC2 instance**:
  ```bash
  aws ec2 terminate-instances --instance-ids <instance-id>
  ```

- **Describe EC2 instances**:
  ```bash
  aws ec2 describe-instances
  ```

### 3. **AWS S3 Commands**

- **Upload a file to S3**:
  ```bash
  aws s3 cp <file-path> s3://<bucket-name>/<file-name>
  ```

- **List files in a bucket**:
  ```bash
  aws s3 ls s3://<bucket-name>/
  ```

- **Delete a file from S3**:
  ```bash
  aws s3 rm s3://<bucket-name>/<file-name>
  ```

- **Sync files from a local directory to S3**:
  ```bash
  aws s3 sync <local-dir> s3://<bucket-name>/ --delete
  ```

### 4. **AWS RDS Commands**

- **Create a new RDS instance**:
  ```bash
  aws rds create-db-instance --db-instance-identifier <db-instance-id> --allocated-storage 20 --db-instance-class db.t2.micro --engine mysql --master-username <username> --master-user-password <password> --backup-retention-period 3
  ```

- **Describe RDS instances**:
  ```bash
  aws rds describe-db-instances
  ```

- **Delete an RDS instance**:
  ```bash
  aws rds delete-db-instance --db-instance-identifier <db-instance-id> --skip-final-snapshot
  ```

### 5. **AWS CloudWatch Commands**

- **Create an alarm in CloudWatch**:
  ```bash
  aws cloudwatch put-metric-alarm --alarm-name <alarm-name> --metric-name <metric-name> --namespace <namespace> --statistic Average --period 60 --threshold <threshold> --comparison-operator GreaterThanThreshold --evaluation-periods 1 --alarm-actions <sns-topic-arn>
  ```

- **Describe CloudWatch alarms**:
  ```bash
  aws cloudwatch describe-alarms
  ```

- **List CloudWatch logs**:
  ```bash
  aws logs describe-log-groups
  ```

- **Get CloudWatch logs for a specific log group**:
  ```bash
  aws logs filter-log-events --log-group-name <log-group-name>
  ```

### 6. **AWS Lambda Commands**

- **Create a Lambda function**:
  ```bash
  aws lambda create-function --function-name <function-name> --runtime nodejs14.x --role <role-arn> --handler <handler-name> --zip-file fileb://<zip-file-path>
  ```

- **Invoke a Lambda function**:
  ```bash
  aws lambda invoke --function-name <function-name> output.txt
  ```

- **Delete a Lambda function**:
  ```bash
  aws lambda delete-function --function-name <function-name>
  ```

### 7. **AWS IAM Commands**

- **Create a new IAM user**:
  ```bash
  aws iam create-user --user-name <user-name>
  ```

- **Attach a policy to an IAM user**:
  ```bash
  aws iam attach-user-policy --user-name <user-name> --policy-arn arn:aws:iam::aws:policy/<policy-name>
  ```

- **List IAM users**:
  ```bash
  aws iam list-users
  ```

### 8. **AWS SNS Commands**

- **Create a new SNS topic**:
  ```bash
  aws sns create-topic --name <topic-name>
  ```

- **Subscribe to an SNS topic**:
  ```bash
  aws sns subscribe --topic-arn <topic-arn> --protocol email --notification-endpoint <email-address>
  ```

- **Publish a message to an SNS topic**:
  ```bash
  aws sns publish --topic-arn <topic-arn> --message "Message content"
  ```

### 9. **AWS CloudFormation Commands**

- **Create a CloudFormation stack**:
  ```bash
  aws cloudformation create-stack --stack-name <stack-name> --template-body file://<template-file>
  ```

- **Describe CloudFormation stacks**:
  ```bash
  aws cloudformation describe-stacks
  ```

- **Delete a CloudFormation stack**:
  ```bash
  aws cloudformation delete-stack --stack-name <stack-name>
  ```

### 10. **AWS Auto Scaling Commands**

- **Create an Auto Scaling group**:
  ```bash
  aws autoscaling create-auto-scaling-group --auto-scaling-group-name <group-name> --launch-configuration-name <config-name> --min-size 1 --max-size 3 --desired-capacity 2 --availability-zones <zone>
  ```

- **Update an Auto Scaling group**:
  ```bash
  aws autoscaling update-auto-scaling-group --auto-scaling-group-name <group-name> --desired-capacity 3
  ```

- **Delete an Auto Scaling group**:
  ```bash
  aws autoscaling delete-auto-scaling-group --auto-scaling-group-name <group-name> --force-delete
  ```

---

