package com.emard;

import software.amazon.awscdk.CfnOutput;
import software.amazon.awscdk.services.s3.Bucket;
import software.constructs.Construct;
import software.amazon.awscdk.Stack;
import software.amazon.awscdk.StackProps;
// import software.amazon.awscdk.Duration;
// import software.amazon.awscdk.services.sqs.Queue;

public class BucketStack extends Stack {
    public BucketStack(final Construct scope, final String id) {
        this(scope, id, null);
    }

    public BucketStack(final Construct scope, final String id, final StackProps props) {
        super(scope, id, props);
        Bucket bucket = new Bucket(this, "demobucket1");

        CfnOutput cfnOutput = CfnOutput.Builder.create(this, "outputbucket")
                .value(bucket.getBucketName())
                .build();
    }
}
