import json

def lambda_handler(event, context):

    user = event['user']
    message = event['message']

    # In real system this sends email / SNS
    print("Sending notification to:", user)
    print("Message:", message)

    return {
        'statusCode': 200,
        'body': json.dumps('Notification sent successfully')
    }
