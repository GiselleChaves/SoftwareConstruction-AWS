# Cria o repositório no ECR
resource "aws_ecr_repository" "lambda_repo" {
  name = "cs-lambda"
}

# Get subnet ids from the default VPC so Lambda ENIs are created there
data "aws_subnets" "default_vpc" {
  filter {
    name   = "vpc-id"
    values = [data.aws_vpc.default.id]
  }
}

resource "aws_lambda_function" "app" {
  function_name = "cs_lambda"
  package_type  = "Image"
  image_uri     = "${aws_ecr_repository.lambda_repo.repository_url}:latest"
  memory_size   = 1024
  timeout       = 30
  role          = "arn:aws:iam::${data.aws_caller_identity.current.account_id}:role/LabRole"
  environment {
    variables = {
      SPRING_DATASOURCE_URL         = "jdbc:postgresql://${aws_db_instance.postgres.address}:${aws_db_instance.postgres.port}/${aws_db_instance.postgres.db_name}"
      SPRING_DATASOURCE_USERNAME    = aws_db_instance.postgres.username
      SPRING_DATASOURCE_PASSWORD    = aws_db_instance.postgres.password
      SPRING_JPA_HIBERNATE_DDL_AUTO = "update"
    }
  }
  # Place Lambda in the same VPC as RDS so it can connect to the database
  vpc_config {
    subnet_ids         = data.aws_subnets.default_vpc.ids
    security_group_ids = [data.aws_security_group.default.id]
  }
}
