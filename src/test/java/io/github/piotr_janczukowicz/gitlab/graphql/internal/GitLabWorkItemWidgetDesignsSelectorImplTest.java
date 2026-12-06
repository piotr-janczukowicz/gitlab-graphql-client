package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignCollectionCopyState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignCollectionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetType;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemWidgetDesignsSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"designCollection\":{\"copyState\": \"READY\"}" + "," + "\"type\":\"AGENT_PLAN\"" + "}";

    private static List<Object> readWithArguments(final GitLabWorkItemWidgetDesignsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.designCollection(GitLabDesignCollectionSelector::copyState));
        values.add(selector.type());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabWorkItemWidgetDesignsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabWorkItemWidgetDesignsSelectorImpl::new,
                GitLabWorkItemWidgetDesignsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(GitLabDesignCollectionCopyState.READY, GitLabWorkItemWidgetType.AGENT_PLAN);
    }
}
