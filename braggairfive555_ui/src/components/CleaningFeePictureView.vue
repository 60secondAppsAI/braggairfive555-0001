<template> 


    <div>
        <div class="row card-container">
            <div class="col cleaningFee-card" v-for="cleaningFee in cleaningFees" :key="cleaningFee.cleaningFeeId">
                <div class="cleaningFee-info">
                
                         <div class="cleaningFee-image">
                            <img :src="require('@/assets/a01.png')" alt="CleaningFee image" class="cleaningFee-img" />
                        </div>

        		<div class="cleaningFee-name"><a :href="'#cleaningFee/' +  cleaningFee.cleaningFeeId"  target="_blank" class="cleaningFee-link">{{ cleaningFee.amount }}</a></div>
		  	  
                </div>
            </div>
        </div>
    </div>
</template>
  
<script>

export default {
    components: {
    },
    props: {
        cleaningFees: Array,
    },

    methods: {

    },
};
</script>
  
<style scoped>
.card-container {
    display: flex;
    column-gap: 15px;
    flex-wrap: wrap;
    margin: 5px;

}

.card {
    max-width: 230px;

}

.cleaningFee-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.cleaningFee-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.cleaningFee-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.cleaningFee-info {
    margin-top: 0px;
}

.cleaningFee-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.cleaningFee-details p {
    margin-top: 0px;
    text-align: left;
}

.cleaningFee-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.cleaningFee-image {
	height: 200px;

}

.cleaningFee-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
