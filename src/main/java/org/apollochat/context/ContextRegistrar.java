package org.apollochat.context;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class ContextRegistrar {

    private static final List<Context> contexts = new ArrayList<>();

    public void registerContext(Context context) {
        contexts.add(context);


    }

    public void registerContexts(Context... contexts) {
        for (Context context : contexts) {
            registerContext(context);
        }
    }

    public void registerContexts(List<Context> contexts) {
        for (Context context : contexts) {
            registerContext(context);
        }
    }

    public void unregisterContext(Context context) {
        contexts.remove(context);
    }

    public void unregisterContexts(Context... contexts) {
        for (Context context : contexts) {
            unregisterContext(context);
        }
    }

    public void unregisterContexts(List<Context> contexts) {
        for (Context context : contexts) {
            unregisterContext(context);
        }
    }

    public List<Context> getContexts() {
        return contexts;
    }

    public Context getContext(String contextName) {
        for (Context context : contexts) {
            if (context.getContextName().equals(contextName)) {
                return context;
            }
        }
        return null;
    }

    public Context getContextByPath(String contextPath) {
        for (Context context : contexts) {
            if (context.getContextPath().equals(contextPath)) {
                return context;
            }
        }
        return null;
    }

    public HashMap<String, Context> getContextsByPath(String contextPath) {
        HashMap<String, Context> contexts = new HashMap<>();
        for (Context context : ContextRegistrar.contexts) {
            if (context.getContextPath().equals(contextPath)) {
                contexts.put(context.getContextName(), context);
            }
        }
        return contexts;
    }

    public HashMap<String, Context> getContextsByName(String contextName) {
        HashMap<String, Context> contexts = new HashMap<>();
        for (Context context : ContextRegistrar.contexts) {
            if (context.getContextName().equals(contextName)) {
                contexts.put(context.getContextName(), context);
            }
        }
        return contexts;
    }



}
