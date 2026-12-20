package com.emard;

import software.amazon.awscdk.CfnOutput;
import software.amazon.awscdk.services.s3.Bucket;
import software.amazon.awscdk.services.s3.BucketProps;
import software.constructs.Construct;
import software.amazon.awscdk.Stack;
import software.amazon.awscdk.StackProps;

public class BucketStack extends Stack {
    public BucketStack(final Construct scope, final String id) {
        this(scope, id, null);
    }

    public BucketStack(final Construct scope, final String id, final StackProps props) {
        super(scope, id, props);
        BucketProps bucketProps = BucketProps.builder()
                .bucketName("testdemo201226")
                .versioned(false)
                .build();
        Bucket bucket = new Bucket(this, "demobucket1", bucketProps)
                ;

        CfnOutput cfnOutput = CfnOutput.Builder.create(this, "outputbucket")
                .value(bucket.getBucketName())
                .build();
    }
}
