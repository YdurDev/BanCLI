#-TODO
##-Experiment with try-with-resources,both in the classes that call the factory,but also within the factory itself.

##-The app was built-out to have Account and its respective balance in a separate table from User entities so that it can be scaled-out to facilitate One User having many Accounts

##-Consolidate DBInitializer to a single function and fit accounts/user init inside. 

##--Use Generated values to create auto-incrementing IDs in the DB instead of using the unique username.

##--Going to opt for querying the DB every time to verify user-credentials, later-on will change to keep a registeredUser's list in-memory (probably business layer) to cache data and reduce DB operations 

##-- Maybe add an entity that holds both username and password to later pull-from for verifying credentials

##- Overhaul the application to remove API fields username and password, and possibly replace with additional SQL queries to facilitate that specific data's retrieval

##- Add a ag after user's input ">>b[Bank]" to denote what action was taken.

##- Currently the data-flow has the application send to the DB DIRECTLY, should use the User Entity Model to extract and feed to DB query [Complete] 


#----------------------------------------------------------

#-NEXT

##--Add balance to USER-class so we can start Implementing Bank Operations [COMPLETE]

##- Implement Bank Operations
    ###- Deposit [Complete]
    ###- Withdraw [Complete]
    ###- Transfer [Complete]
    ###- Get Balance
        #- Right now the in-memory balance is stale when first creating  a user,after deposit and when withdrawing, to fix this i want to add a 
        helper method to Business layer-downward to keep the balance updated before withdraws, and after updates
    ###- Multiple Accounts
        #- Add Accounts Entity
        #-


    