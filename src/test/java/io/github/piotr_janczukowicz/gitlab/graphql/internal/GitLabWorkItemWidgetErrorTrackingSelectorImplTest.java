package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabErrorTrackingStackTraceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabErrorTrackingStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetType;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemWidgetErrorTrackingSelectorImplTest {

    private static final String RESPONSE = "{" + "\"identifier\":\"1\"" + ","
            + "\"stackTrace\":{\"nodes\": [{\"absolutePath\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"status\":\"SUCCESS\"" + "," + "\"type\":\"AGENT_PLAN\"" + "}";

    private static List<Object> readWithArguments(final GitLabWorkItemWidgetErrorTrackingSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.identifier());
        values.add(selector.stackTrace(Paging.first(1), GitLabErrorTrackingStackTraceSelector::absolutePath));
        values.add(selector.status());
        values.add(selector.type());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabWorkItemWidgetErrorTrackingSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabWorkItemWidgetErrorTrackingSelectorImpl::new,
                GitLabWorkItemWidgetErrorTrackingSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        BigInteger.ONE,
                        new Connection<>(List.of("x"), false, null),
                        GitLabErrorTrackingStatus.SUCCESS,
                        GitLabWorkItemWidgetType.AGENT_PLAN);
    }
}
