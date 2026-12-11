package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabArtifactCentralRepositoryStatisticsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"imagesCount\":\"1\"" + "," + "\"packagesCount\":\"1\"" + "}";

    private static List<Object> readWithArguments(
            final GitLabArtifactCentralRepositoryStatisticsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.imagesCount());
        values.add(selector.packagesCount());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabArtifactCentralRepositoryStatisticsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabArtifactCentralRepositoryStatisticsSelectorImpl::new,
                GitLabArtifactCentralRepositoryStatisticsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(BigInteger.ONE, BigInteger.ONE);
    }
}
